import { createApp } from 'vue'

import App from './App.vue'

import router from './router'

import 'bootstrap/dist/css/bootstrap.min.css'

import BaseButton from './components/base/BaseButton.vue'
import BaseHeading from './components/base/BaseHeading.vue'

const app = createApp(App)

app.use(router)

app.component('base-button', BaseButton)
app.component('base-heading', BaseHeading)

app.mount('#app')
