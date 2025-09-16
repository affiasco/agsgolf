<template>
  <div id="container">
    <form @submit.prevent="submitForm">
      <label for="delete" class="form-label">What product would you like to delete?</label>
      <div>
        <div v-if="isDeleted" id="found">Product Deleted!</div>
        <div v-if="productNotFound" id="not-found">Product not found!</div>
      </div>
      <input
        type="text"
        class="form-control"
        placeholder="Product Name"
        :class="{ 'is-invalid': v$.productName.$error }"
        @blur="() => handleFieldBlur('productName')"
        v-model="productName"
      />
      <div v-if="v$.productName.$error" class="invalid-feedback">Product name is required.</div>

      <button class="btn btn-danger">Delete</button>
    </form>
  </div>
</template>

<script setup lang="ts">
import { checkProductForId, deleteProduct } from '@/helpers/productHelpers'
import useVuelidate from '@vuelidate/core'
import { required } from '@vuelidate/validators'

import { ref } from 'vue'

const productName = ref('')
const isDeleted = ref(false)
const productNotFound = ref(false)

const rules = {
  productName: { required },
}

const v$ = useVuelidate(rules, { productName })

function handleFieldBlur(field: keyof typeof v$.value, callback?: () => void) {
  v$.value[field].$touch()
}

async function submitForm() {
  v$.value.$touch()
  if (v$.value.$invalid) {
    console.warn('Form is invald')
    return
  }

  const productId = await checkProductForId(productName.value.toLowerCase().trim())

  const statusCode = await deleteProduct(productId!)
  if (statusCode === 200) {
    isDeleted.value = true
  } else {
    isDeleted.value = false
  }
  productNotFound.value = isDeleted.value ? false : true
  v$.value.$reset()
}
</script>

<style scoped lang="scss">
#container {
  display: flex;
  align-items: center;
  justify-content: center;
}

form {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  gap: 1rem;

  width: 50%;
  border: 1px solid black;
  border-radius: 10px;
  padding: 1.5rem;
  margin: 2rem 1rem 11rem 1rem;

  div {
    display: flex;
    justify-content: center;
    align-items: center;
    width: 80%;
    border-radius: 10px;
    font-size: 2rem;
  }

  .invalid-feedback {
    display: flex;
    font-size: 1rem;
  }

  #found {
    color: green;
  }

  #not-found {
    color: red;
  }
}
</style>
