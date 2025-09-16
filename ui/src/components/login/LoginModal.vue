<template>
  <div class="modal show" tabindex="-1">
    <div class="modal-dialog">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title">Admin Login</h5>
          <button
            type="button"
            class="btn-close"
            aria-label="Close"
            @click="$emit('close')"
          ></button>
        </div>
        <div class="modal-body">
          <div>
            <form class="form" @submit.prevent="submitLogin">
              <div>
                <input type="text" placeholder="Username" v-model="username" />
              </div>
              <div>
                <input type="password" placeholder="Password" v-model="password" />
              </div>
              <div v-if="loginError" id="login-error">
                <div>Login Error. Is your username and password correct?</div>
              </div>

              <div class="modal-footer">
                <base-button class="btn btn-primary form-control" type="submit">Login</base-button>
                <base-button
                  class="btn btn-danger form-control"
                  type="button"
                  @click="$emit('close')"
                  >Cancel</base-button
                >
              </div>
            </form>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, defineEmits, defineProps } from 'vue'

defineProps({
  loginError: {
    type: Boolean,
    required: true,
    validator: (value: boolean) => {
      return typeof value === 'boolean'
    },
  },
})

const emit = defineEmits(['close', 'login'])

const username = ref('')
const password = ref('')

function submitLogin() {
  emit('login', { username: username.value, password: password.value })
}
</script>

<style scoped lang="scss">
.show {
  display: block;
  background: rgba(0, 0, 0, 0.5);
}

form {
  display: flex;
  flex-direction: column;
  gap: 1rem;
  justify-content: center;
  align-items: center;

  label {
    margin-right: 1rem;
  }

  input {
    padding: 0.2rem;
    border-radius: 5px;
  }
}

#login-error {
  font-size: 1.1rem;
  color: red;
}

.modal-footer {
  width: 90%;
  display: flex;
  justify-content: center;
  align-items: center;

  button {
    width: 25%;
  }
}
</style>
