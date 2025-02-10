package bolognajs

class HelloController {

    def index() {
        render(view: "/vuePage", model: [vueJsFile: "HelloPage.js"])
    }

    def myComponent() {
        render(view: "/myComponent", model: [text: 'My Text from Controller'])
    }
}