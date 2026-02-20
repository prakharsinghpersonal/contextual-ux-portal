import { createApp } from 'vue'

const App = {
    data() {
        return {
            message: 'Welcome to ContextualUX Portal',
            contextData: null
        }
    },
    mounted() {
        console.log("Vue App Mounted");
        this.fetchContext();
    },
    methods: {
        async fetchContext() {
            // Simulate API call to Java backend
            this.contextData = { userSegment: "Premium", theme: "Dark" };
        }
    },
    template: `
    <div id="app">
      <h1>{{ message }}</h1>
      <div v-if="contextData" class="context-card">
        <p>User Segment: {{ contextData.userSegment }}</p>
        <p>Theme: {{ contextData.theme }}</p>
      </div>
    </div>
  `
}

createApp(App).mount('#app')
