<template>
  <div>
    <router-link :to="{ path: '/product-management/add-update-product' }">
      <base-button :class="{ active: isActive('/add-update-product'), 'btn-primary': true }"
        >Add Or Update</base-button
      >
    </router-link>
    <router-link :to="{ path: '/product-management/delete-product' }">
      <base-button :class="{ active: isActive('/delete-product'), 'btn-primary': true }"
        >Remove</base-button
      >
    </router-link>
  </div>
</template>

<script setup lang="ts">
import { useRoute } from 'vue-router'

const route = useRoute()

function isActive(subPath: string): boolean {
  return route.path.includes(subPath)
}
</script>

<style scoped lang="scss">
div {
  display: flex;
  gap: 6rem;
  justify-content: center;
  align-items: center;
  margin: 1rem;
}
</style>
