import grails.converters.JSON
import org.apache.commons.lang.RandomStringUtils
import org.springframework.web.servlet.support.RequestContextUtils

class VueTagLib {
    static namespace = "vue"
    static defaultEncodeAs = "raw"

    def createApp = { attrs, body ->
        String vueComponent = attrs.vueComponent
        String cssClass = attrs.cssClass ?: ""
        Map props = attrs.props ?: [:]

        def id = RandomStringUtils.randomAlphabetic(16)
        out << """
<script type="module">
      import {${vueComponent} as App, i18nPlugin, createApp} from "http://localhost:5173/src/main.js"
    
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
