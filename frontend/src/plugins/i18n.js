export default {
    install: (app, options) => {

        // set selected language
        app.config.globalProperties.$language = () => {
            return options.language;
        }

        // inject a globally available $t() method
        app.config.globalProperties.$t = (key, ...values) => {
            // bridges translations from jquery
            return $.i18n.prop(key, values)
        }
    }
}
