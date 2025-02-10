export default {
  props: {
    text: String
  },
  template: `
<button>My Button {{ this.text }}</button>
`
}