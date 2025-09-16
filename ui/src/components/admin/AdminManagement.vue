<template>
  <div id="form-container">
    <div id="list-admins">
      <base-button class="btn btn-info" id="list-admin-btn" @click.prevent="displayAdmins"
        >List Admins</base-button
      >
      <ul v-if="showAdmins" v-for="admin in admins" :key="admin.id">
        <li>{{ admin.username }}</li>
      </ul>
    </div>
    <form @submit.prevent="submitForm">
      <div id="admin-details">
        To <strong>add</strong> a new admin supply a username and a password. <br />
        To <strong>remove</strong> an admin enter only their email. <br />
        To <strong>update</strong> an existing admin's information delete them and recreate.
      </div>
      <div id="options">
        <div>Admin action:</div>
        <label>
          <input type="radio" name="add" value="add" @click="removeSuccess" v-model="addRemove" />
          Add </label
        ><br />
        <label>
          <input
            type="radio"
            name="remove"
            value="remove"
            @click="removeSuccess"
            v-model="addRemove"
          />
          Remove </label
        ><br />
      </div>

      <div id="success" v-if="successfulChange">Success!</div>

      <div>
        <label for="add" class="form-label">Admin Username: </label>
        <input
          type="text"
          class="form-control"
          :class="{ 'is-invalid': v$.username.$error }"
          @blur="() => handleFieldBlur('username')"
          v-model="username"
          placeholder="example@agsgolf.com"
        />
        <div v-if="v$.username.$error" class="invalid-feedback">Username is required.</div>
      </div>
      <div v-if="addRemove === 'add'">
        <label for="add" class="form-label">Admin Password: </label>
        <input
          type="password"
          class="form-control"
          :class="{ 'is-invalid': v$.password.$error }"
          @blur="() => handleFieldBlur('password')"
          v-model="password"
          placeholder="At least 8 characters"
        />
        <div v-if="v$.password.$error" class="invalid-feedback">
          <div v-if="v$.password.required.$invalid">Password is required.</div>
          <div v-if="v$.password.minLength.$invalid">{{ v$.password.minLength?.$message }}</div>
        </div>
      </div>
      <div id="btn-wrapper">
        <button class="btn btn-success">Submit</button>
      </div>
    </form>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { required, minLength } from '@vuelidate/validators'
import { getAdminData, addNewAdmin, removeAdmin } from '@/helpers/adminHelper'
import { type User } from '@/types/user.type'
import useVuelidate from '@vuelidate/core'

const username = ref('')
const password = ref('')
const addRemove = ref('add')
const showAdmins = ref(false)
const admins = ref<[UserWithId]>()
const successfulChange = ref(false)

const rules = computed(() => {
  if (addRemove.value === 'add') {
    return {
      username: { required },
      password: { required, minLength: minLength(8) },
    }
  } else {
    return {
      username: { required },
      password: {},
    }
  }
})

const v$ = useVuelidate(rules, { username, password })

function handleFieldBlur(field: keyof typeof v$.value) {
  v$.value[field].$touch()
}

async function submitForm() {
  v$.value.$touch()
  if (v$.value.$invalid) {
    console.warn('Form is invalid')
    console.log(v$.value)
    return
  }

  const user: User = {
    username: username.value,
    password: password.value,
  }

  if (addRemove.value === 'add') {
    const responseCode = await addNewAdmin(user)

    if (responseCode === 201) {
      username.value = ''
      password.value = ''
      v$.value.$reset()
      successfulChange.value = true
    }
  } else if (addRemove.value === 'remove') {
    password.value = ''
    const responseCode = await removeAdmin(user)
    successfulChange.value = false

    if (responseCode === 200) {
      username.value = ''
      password.value = ''
      v$.value.$reset()
      successfulChange.value = true
    }
  }
}
function removeSuccess() {
  successfulChange.value = false
  v$.value.$reset()
}
async function displayAdmins() {
  admins.value = await getAdminData()
  showAdmins.value = !showAdmins.value
}

interface UserWithId extends User {
  id: number
  role: 'ADMIN'
}
</script>

<style scoped lang="scss">
#form-container {
  display: flex;
  justify-content: center;
  flex-direction: column;
  align-items: center;
  margin-bottom: 7rem;
}

form {
  display: flex;
  flex-direction: column;
  align-content: center;
  width: 40%;
  border: 1px solid black;
  border-radius: 10px;
  padding: 1rem;
  margin-top: 2rem;

  label {
    margin: 0.2rem;
  }
}

#list-admins {
  display: flex;
  flex-direction: column;
  flex-wrap: wrap;
  gap: 0.5rem;
  padding: 1rem 1rem 0 1rem;
  width: 15%;

  ul {
    display: flex;
    flex-direction: row;
    list-style: none;
    justify-content: center;
    align-items: center;
    padding: 0;
    margin: 0;
  }

  li {
    padding: 0;
  }
}

#admin-details {
  display: block;
  padding: 0.5 1rem 1rem 1rem;
  margin: auto;
}

#options {
  display: flex;
  justify-content: flex-start;
  align-items: center;
  gap: 1rem;
  margin: 1rem 0;
}

#btn-wrapper {
  display: flex;
  justify-content: center;
  padding: 0.5rem;
  margin: 1rem;
}

#success {
  display: flex;
  justify-content: center;
  align-items: center;
  font-size: 2em;
  color: green;
}
</style>
