<template>
  <header>
    <nav>
      <div id="nav-title">Annapolis Golf Supply</div>
      <div id="nav-actions" v-if="loggedIn">
        <ul>
          <li>
            <router-link to="/products">
              <base-button :class="{ active: isActive('/products') }">Products</base-button>
            </router-link>
          </li>
          <li>
            <router-link to="/product-management/add-update-product">
              <base-button :class="{ active: isActive('/product-management') }"
                >Product Management</base-button
              >
            </router-link>
          </li>
          <li>
            <router-link to="/reports" active-class="active">
              <base-button :class="{ active: isActive('/reports') }">Reports</base-button>
            </router-link>
          </li>
          <li>
            <router-link to="/admins" active-class="active">
              <base-button :class="{ active: isActive('/admins') }">Admins</base-button>
            </router-link>
          </li>
        </ul>
      </div>
    </nav>
  </header>
</template>

<script lang="ts" setup>
import { defineProps } from 'vue'
import { useRoute } from 'vue-router'

defineProps({
  loggedIn: {
    type: Boolean,
    required: true,
    validator: (value: boolean) => {
      return typeof value === 'boolean'
    },
  },
})

const route = useRoute()

function isActive(basePath: string): boolean {
  return route.path.startsWith(basePath)
}
</script>

<style scoped style="scss">
header {
  width: 100vw;
  border-bottom: 1px solid black;
}

nav {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  margin-bottom: 2rem;
}

#nav-title {
  padding-top: 1rem;
  font-size: 3rem;
}

#admin-login {
  margin: 0.3rem;
}

#nav-actions {
  width: 100%;
}

ul {
  margin: 0;
  display: flex;
  justify-content: center;
  align-items: center;
  padding-top: 1rem;
  gap: 4rem;

  li {
    list-style: none;
  }
}

button {
  color: grey;
  font-weight: bold;
  font-size: 1.2rem;
}
</style>
