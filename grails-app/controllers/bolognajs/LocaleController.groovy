package bolognajs

import org.springframework.core.io.Resource

class LocaleController {

    def messageProperties() {
        String propertyFileName = params.messageProperty
        Resource resource = grailsApplication.getMainContext().getResource("WEB-INF/grails-app/i18n/${propertyFileName}")
        if (!resource.exists()) {
            resource = grailsApplication.getMainContext().getResource("classpath:/grails-app/i18n/${propertyFileName}")
        }

        if (!resource.exists()) {
            render(status: 404)
            return
        }

        render(file: resource.file, contentType: "text/plain")
    }
}
