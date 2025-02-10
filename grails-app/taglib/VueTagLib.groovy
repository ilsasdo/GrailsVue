import grails.converters.JSON
import org.apache.commons.lang.RandomStringUtils
import org.springframework.web.servlet.support.RequestContextUtils

class VueTagLib {
    static namespace = "vue"
    static defaultEncodeAs = "raw"

    def createApp = { attrs, body ->
        String vueJsFile = attrs.vueJsFile
        String cssClass = attrs.cssClass ?: ""
        Map props = attrs.props ?: [:]

        def id = RandomStringUtils.randomAlphabetic(16)
        out << """
<script type="module">
      import i18nPlugin from "/GrailsVue/static/js/i18n.js"
      import App from "/GrailsVue/static/js/vue/${vueJsFile}"
    
      const {createApp} = Vue;
    
      // required to let JQuery load the translations
      \$(document).ready(function () {
        createApp(App, ${props as JSON})
            .use(i18nPlugin, {language: '${RequestContextUtils.getLocale(request)?.language ?: "it"}'})
            .mount('#${id}')
      })
</script>
<div id="${id}" class="${cssClass}">
    <app></app>
</div>
"""
    }
}
