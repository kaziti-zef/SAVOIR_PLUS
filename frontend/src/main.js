import { createPinia } from 'pinia'
import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import './commun/styles/main.css'

createApp(App).use(createPinia()).use(router).mount('#app')
