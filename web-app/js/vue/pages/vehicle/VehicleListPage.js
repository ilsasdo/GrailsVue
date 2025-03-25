import BaseLink from '../../components/BaseLink.js'
import VehicleApi from './VehicleApi.js'

// nb: option api!
export default {
  components: {BaseLink},
  data() {
    return {
      message: 'Hello From Vue!',
      counter: 0,
      api: new VehicleApi(),
      vehicles: []
    }
  },

  mounted() {
    this.api.search(response => this.vehicles = response.data)
  },

  // language=Vue
  template: `
    <div>
      <h1>{{this.message}}</h1>
      <BaseLink href="/vehicle/create">
        {{$t('create.new.vehicle')}}
      </BaseLink>
      <table border="1">
        <thead>
        <tr>
          <th>{{$t('vehicle.id')}}</th>
          <th>{{$t('vehicle.make')}}</th>
          <th>{{$t('vehicle.model')}}</th>
          <th>{{$t('vehicle.year')}}</th>
          <th>{{$t('vehicle.plate')}}</th>
          <th>{{$t('vehicle.color')}}</th>
        </tr>
        </thead>
        <tbody>
        <tr v-for="vehicle in vehicles">
          <td>
            <BaseLink :href="'/vehicle/edit/'+ vehicle.id">
              {{vehicle.id}}
            </BaseLink>
          </td>
          <td>{{vehicle.model.make.name}}</td>
          <td>{{vehicle.model.name}}</td>
          <td>{{vehicle.model.year}}</td>
          <td>{{vehicle.plate}}</td>
          <td>{{vehicle.color}}</td>
        </tr>
        </tbody>
      </table>
    </div>
  `
}