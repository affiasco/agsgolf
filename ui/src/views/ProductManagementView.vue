<template>
  <ProductManagement v-if="loggedIn"></ProductManagement>
  <BaseNotFound v-else></BaseNotFound>
</template>

<script lang="ts" setup>
import ProductManagement from '@/components/productManagement/ProductManagement.vue'
import BaseNotFound from '@/components/base/BaseNotFound.vue'

import { inject, type Ref } from 'vue'

const loggedIn = inject<Ref<boolean>>('loggedIn')

if (!loggedIn || loggedIn.value === null || typeof loggedIn.value !== 'boolean') {
  throw new Error('Loggedin value not provided, is null, or is not of type boolean')
}
</script>
