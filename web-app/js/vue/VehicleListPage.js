// nb: option api!
export default {
  data() {
    return {
      message: 'Hello From Vue!',
      counter: 0
    }
  },
  // language=Vue
  template: `
<div>
  <h1>{{this.message}}</h1>
  <span>It would be nice to display a vehicle list here</span>
  <br/>
  <b>Translated label: {{ $t('vehicle.list.page.title') }}</b>
  <p>
    <button @click="counter++">count is: {{ counter }}</button>
  </p>
</div>
`
}