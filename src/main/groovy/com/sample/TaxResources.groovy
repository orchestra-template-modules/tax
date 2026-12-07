package com.sample


import ir.moke.microfox.api.http.annotation.Path
import ir.moke.orchestra.api.ModuleLogger
import ir.moke.orchestra.api.annotation.Rest

@Rest
@Path("/api")
class TaxResources {
    private static final ModuleLogger logger = ModuleLogger.getLogger(TaxResources)

    @Path("/tax")
    static void tax() {
        logger.info("Service tax called")
    }
}
