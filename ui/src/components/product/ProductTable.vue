<template>
  <div id="table-container">
    <table
      border="1"
      cellspacing="0"
      cellpadding="8"
      class="table table-striped-columns table-light"
    >
      <thead>
        <tr class="table-light">
          <th class="table-light">Product</th>
          <th class="table-light">Details</th>
          <th class="table-light">Description</th>
          <th class="table-light">Stock</th>
          <th class="table-light">Price</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="data in filteredProducts" :key="data.productId" class="table-light">
          <td class="table-light">{{ data.productName }}</td>
          <td class="table-light" id="details-cell">{{ displayDetails(data) }}</td>
          <td class="table-light">{{ data.productDescription }}</td>
          <td class="table-light">{{ data.productStock }}</td>
          <td class="table-light">{{ data.productPrice }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup lang="ts">
import { inject, computed, onMounted, ref, type Ref } from 'vue'
import { capitalizedString, getProductData } from '@/helpers/productHelpers'
import type { GolfClub, Accessory } from '@/types/product.type'

const productData = inject<Ref<GolfClub[] | Accessory[]>>('productData', ref([]))
const searchQuery = inject<Ref<string>>('searchQuery', ref(''))

if (!searchQuery || searchQuery.value === null || typeof searchQuery.value !== 'string') {
  throw new Error('Injected search query must exist, not be null, or be of type string')
}

if (!productData || productData.value === null) {
  throw new Error('Product data not provided or is null')
}

const filteredProducts = computed(() => {
  const currentQuery = searchQuery.value.toLowerCase().trim()
  return productData.value.filter(
    (product) =>
      product.productName.toLowerCase().includes(currentQuery) ||
      product.productDescription.toLowerCase().includes(currentQuery),
  )
})

const displayDetails = (data: any) => {
  if (data.clubType !== undefined) {
    const clubType = capitalizedString(data.clubType)
    const shaftType = capitalizedString(data.shaftType)
    return `${shaftType} ${clubType}\n${data.clubLength}″ length ${data.clubLoft}° loft`
  } else {
    if (data.accessoryType !== 'GPS') {
      const accessory = data.accessoryType.toLowerCase()
      return capitalizedString(accessory)
    }
    return data.accessoryType
  }
}

onMounted(async () => {
  productData.value = await getProductData()
})
</script>

<style scoped lang="scss">
#table-container {
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 2rem;
  overflow-x: auto;
}

td,
th {
  padding: 1rem;
  text-align: center;
  display: table-cell;
  vertical-align: middle;
}

#add-remove {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 1rem;
}

#details-cell {
  white-space: pre-wrap;
}
</style>
