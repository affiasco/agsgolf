<template>
  <div id="app">
    <TheHeader :loggedIn="loggedIn" />
    <router-view></router-view>
    <TheFooter @open-login="showLoginModal = true" @logout="handleLogout" :loggedIn="loggedIn" />

    <LoginModal
      v-if="showLoginModal"
      @close="((showLoginModal = false), (loginError = false))"
      @login="handleLoginSuccess"
      :loginError="loginError"
    />
  </div>
</template>

<script lang="ts" setup>
import { getProductData } from './helpers/productHelpers'
import { login, logout } from './helpers/authHelper'
import { type User } from '@/types/user.type'
import { ref, provide, onMounted, type Ref } from 'vue'
import { useRouter } from 'vue-router'

import TheHeader from './components/core/TheHeader.vue'
import TheFooter from './components/core/TheFooter.vue'
import LoginModal from './components/login/LoginModal.vue'

const router = useRouter()

const searchQuery = ref('')
const productData = ref([])
const loggedIn = ref(false)
const loginError = ref(false)

const showLoginModal = ref(false)

const userInformation: Ref<User> = ref({ username: null, password: null })

provide('searchQuery', searchQuery)
provide('productData', productData)
provide('loggedIn', loggedIn)

async function handleLoginSuccess(user: User) {
  userInformation.value = user

  const statusCode = await login(user.username, user.password)
  if (statusCode === 200) {
    showLoginModal.value = false
    loggedIn.value = true
    loginError.value = false
    localStorage.setItem('loggedIn', 'true')
    router.push('/products')
  } else {
    showLoginModal.value = true
    loggedIn.value = false
    loginError.value = true
  }
}

async function handleLogout() {
  const statusCode = await logout()

  if (statusCode === 200) {
    loggedIn.value = false
    localStorage.removeItem('loggedIn')
    router.push('/products')
  } else {
    loggedIn.value = true
  }
}

onMounted(async () => {
  productData.value = await getProductData()
  if (localStorage.getItem('loggedIn') === 'true') {
    loggedIn.value = true
  } else {
    loggedIn.value = false
  }
})
</script>

<style global>
:root {
  --dark-green: #65a653;
  --med-green: #87d962;
  --light-green: #a6d98f;
  --beige: #f2d8a7;
  --orange: #f27405;
}

* {
  box-sizing: border-box;
  margin: 0;
  padding: 0;
}
body {
  display: flex;
  flex-direction: column;

  margin: 0;
}

#app {
  display: flex;
  flex-direction: column;
  flex-grow: 1;
  min-height: 100vh;
}

router-view {
  flex-grow: 1;
}
</style>
