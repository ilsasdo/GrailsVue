<script>
// nb: option api!
export default {
  props: ['vehicle'],

  data() {
    return {
      make: null,
    }
  },

  methods: {
    setMake(make) {
      this.make = make;
    }
  },

  computed: {
    isHonda() {
      return this.make === 'Honda';
    }
  }
}
</script>

<template>
<p>
  <span v-if="this.isHonda">Honda Special Component</span>
  <span v-else>Not Honda</span>
</p>
</template>