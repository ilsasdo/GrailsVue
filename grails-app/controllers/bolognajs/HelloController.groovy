package bolognajs

class HelloController {

    def index() {
        render(view: "/vuePage", model: [vueJsFile: "HelloPage.js"])
    }
}