<template>
  <div>
    <base-button @click="downloadReport" class="btn-info">Generate report</base-button>
  </div>
</template>

<script setup lang="ts">
import { getReportCSV } from '@/helpers/reportHelper'

async function downloadReport() {
  await getReportCSV()
}
</script>

<style scoped lang="scss">
div {
  display: flex;
  justify-content: center;
  margin-bottom: 9rem;
}
</style>
