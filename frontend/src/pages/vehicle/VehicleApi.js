import axios from 'axios'

export default class VehicleApi {

  constructor() {
    this.loading = false
    this.error = false
  }

  search(successCallback) {
    this.loading = true
    return axios
    .get(`/vehicle/search`)
    .then(successCallback)
    .catch(reason => this.error = reason)
    .finally(() => this.loading = false)
  }
}