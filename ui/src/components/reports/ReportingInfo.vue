<template>
  <div class="app-container">
    <p>
      Click the 'Generate Report' button below to download a CSV file of all products currently in
      the database. <br />You can find below a two-row table which shows an
      <strong>example</strong> of the structure and available fields:
    </p>
    <div id="table-container">
      <div class="table-responsive">
        <table
          border="1"
          cellspacing="0"
          cellpadding="8"
          class="table table-striped-columns table-light"
        >
          <thead>
            <tr class="table-light">
              <th class="table-light">ProductId</th>
              <th class="table-light">Name</th>
              <th class="table-light">Description</th>
              <th class="table-light">Price</th>
              <th class="table-light">Stock</th>
              <th class="table-light">Type</th>
              <th class="table-light">Club Type</th>
              <th class="table-light">Shaft Type</th>
              <th class="table-light">Club Length</th>
              <th class="table-light">Club Loft</th>
              <th class="table-light">Create Date</th>
              <th class="table-light">Update Date</th>
            </tr>
          </thead>
          <tbody>
            <tr>
              <td class="table-light">1</td>
              <td class="table-light">Callaway Driver</td>
              <td class="table-light">High spin Driver</td>
              <td class="table-light">299.00</td>
              <td class="table-light">10</td>
              <td class="table-light">GOLF CLUB</td>
              <td class="table-light">DRIVER</td>
              <td class="table-light">STIFF</td>
              <td class="table-light">45.0</td>
              <td class="table-light">10.5</td>
              <td class="table-light">2025-08-08 15:01:50.0</td>
              <td class="table-light">2025-08-08 15:01:50.0</td>
            </tr>
            <tr>
              <td class="table-light">2</td>
              <td class="table-light">Nike Polo</td>
              <td class="table-light">Sweat wicking polo</td>
              <td class="table-light">24.99</td>
              <td class="table-light">7</td>
              <td class="table-light">APPAREL</td>
              <td class="table-light">N/A</td>
              <td class="table-light">N/A</td>
              <td class="table-light">N/A</td>
              <td class="table-light">N/A</td>
              <td class="table-light">2025-08-08 15:01:50.0</td>
              <td class="table-light">2025-08-08 15:01:50.0</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.app-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 20px;
  box-sizing: border-box;
  text-align: center;
  overflow-x: auto;
}

#table-container {
  width: 100%;
  max-width: 1200px;
  margin-top: 20px;
  overflow-x: auto;
}

table {
  width: 100%;
  border-collapse: collapse;
}

th,
td {
  padding: 8px;
  text-align: center;
  font-size: 1rem;
}

th {
  background-color: #f8f8f8;
}

@media (max-width: 768px) {
  table {
    font-size: 0.9rem;
  }

  th,
  td {
    padding: 6px;
  }
}
</style>
