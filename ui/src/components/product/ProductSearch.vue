<template>
  <div class="input-group mb-3 container">
    <div id="items">
      <input
        type="text"
        class="form-control"
        v-model="searchQuery"
        placeholder="search for product name or description"
      />
    </div>
  </div>
</template>

<script setup lang="ts">
import { inject, type Ref } from 'vue'

const searchQuery = inject<Ref<string>>('searchQuery')

if (!searchQuery || searchQuery.value === null || typeof searchQuery.value !== 'string') {
  throw new Error('Injected search query must exist, not be null, or be of type string')
}
</script>

<style scoped lang="scss">
.container {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-top: 3rem;
}

#items {
  border: 1px solid grey;
  border-radius: 8px;
  display: flex;
  width: 70%;
}
</style>
