package com.ng.empiretechlabs.sduconnect

import android.app.Application
import com.ng.empiretechlabs.sduconnect.data.DemoRepository
import com.ng.empiretechlabs.sduconnect.data.SessionStore

class SduApp : Application() {
    lateinit var sessionStore: SessionStore
        private set
    lateinit var repository: DemoRepository
        private set

    override fun onCreate() {
        super.onCreate()
        sessionStore = SessionStore(this)
        repository = DemoRepository()
    }
}
