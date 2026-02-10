package org.quarkus.kotlin

import jakarta.enterprise.context.ApplicationScoped

@ApplicationScoped
class GreatingResourceService {

    fun getGreating(name: String): String {
        return "Welcome cotlin $name"
    }
}