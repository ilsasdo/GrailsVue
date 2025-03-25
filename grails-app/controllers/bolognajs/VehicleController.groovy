package bolognajs

import org.apache.commons.lang.math.RandomUtils

class VehicleController {

    private static List<Make> makes = [
            buildMake("Toyota"),
            buildMake("Ford"),
            buildMake("Honda"),
            buildMake("Chevrolet"),
            buildMake("BMW")
    ]

    private static List<Model> models = [
            buildModel("Toyota", "Camry", 2020),
            buildModel("Toyota", "Corolla", 2021),
            buildModel("Toyota", "RAV4", 2022),
            buildModel("Ford", "Fusion", 2020),
            buildModel("Ford", "Escape", 2021),
            buildModel("Ford", "Explorer", 2022),
            buildModel("Honda", "Civic", 2020),
            buildModel("Honda", "Accord", 2021),
            buildModel("Honda", "CR-V", 2022),
            buildModel("Chevrolet", "Malibu", 2020),
            buildModel("Chevrolet", "Equinox", 2021),
            buildModel("Chevrolet", "Traverse", 2022),
            buildModel("BMW", "3 Series", 2020),
            buildModel("BMW", "X5", 2021),
            buildModel("BMW", "5 Series", 2022)
    ]

    private static List<Vehicle> data = [
            buildVehicle("Camry", "ABC123", "Red"),
            buildVehicle("Corolla", "DEF456", "Blue"),
            buildVehicle("RAV4", "GHI789", "Green"),
            buildVehicle("Fusion", "JKL012", "Black"),
            buildVehicle("Escape", "MNO345", "White"),
            buildVehicle("Explorer", "PQR678", "Grey"),
            buildVehicle("Civic", "STU901", "Yellow"),
            buildVehicle("Accord", "VWX234", "Silver"),
            buildVehicle("CR-V", "YZA567", "Beige"),
            buildVehicle("Malibu", "BCD890", "Gold"),
            buildVehicle("Equinox", "EFG123", "Orange"),
            buildVehicle("Traverse", "HIJ456", "Purple"),
            buildVehicle("3 Series", "KLM789", "Brown"),
            buildVehicle("X5", "NOP012", "Pink"),
            buildVehicle("5 Series", "QRS345", "Maroon"),
            buildVehicle("Camry", "TUV678", "Navy"),
            buildVehicle("Corolla", "WXY901", "Olive"),
            buildVehicle("RAV4", "ZAB234", "Teal"),
            buildVehicle("Escape", "CDE567", "Lime"),
            buildVehicle("CR-V", "FGH890", "Aqua")
    ]

    def index() {
        render(view: "/vehicle/list", model: [vehicles: data])
    }

    def list() {
        render(view: "/vehicle/list", model: [vehicles: data])
    }

    def create() {
        render(view: "/vehicle/edit", model: [vehicle: new Vehicle(), makes: makes, models: models])
    }

    def edit() {
        render(view: "/vehicle/edit", model: [vehicle: data.find { it.id == params.id }, makes: makes, models: models])
    }

    def save() {
        Vehicle vehicle = new Vehicle()
        vehicle.id = params.long("id", RandomUtils.nextInt())
        vehicle.plate = params.plate
        vehicle.color = params.color
        vehicle.model = models.find { it.id == params.long("modelId") }
        data.add(vehicle)

        redirect(controller: "vehicle", action: "index")
    }

    private static Make buildMake(String name) {
        Make make = new Make(name: name)
        make.id = RandomUtils.nextInt()
        return make
    }

    private static Model buildModel(String makeName, String name, int year) {
        Model model = new Model(make: makes.find { it.name == makeName }, name: name, year: year)
        model.id = RandomUtils.nextInt()
        return model
    }

    private static Vehicle buildVehicle(String modelName, String plate, String color) {
        Model model = models.find { it.name == modelName }
        Vehicle vehicle = new Vehicle(model: model, plate: plate, color: color)
        vehicle.id = RandomUtils.nextInt()
        return vehicle
    }
}