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
      import i18nPlugin from "/static/js/vue/plugins/i18n.js"
      import App from "/static/js/vue/${vueJsFile}"
    
      const {createApp} = Vue;
    
      // required to let JQuery load the translations
      \$(document).ready(function () {
        let app = createApp(App, ${props as JSON})
            .use(i18nPlugin, {language: '${RequestContextUtils.getLocale(request)?.language ?: "it"}'})
            .mount('#${id}');
        ${body()}
      })
</script>
<div id="${id}" class="${cssClass}">
    <app></app>
</div>
"""
    }
}
