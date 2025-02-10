export default {
  data() {
    return {
      message: 'Hello From Vue!'
    }
  },
  template: `
<div>
  <h1>{{this.message}}</h1>
  <p>
    {{ this.$t('test.label') }}
  </p>
  <a href="/GrailsVue/hello/myComponent">Go to My Component</a>
</div>
`
}