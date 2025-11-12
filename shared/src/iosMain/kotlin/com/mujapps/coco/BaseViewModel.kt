package com.mujapps.coco

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.cancel

actual open class BaseViewModel {
    actual val mScope: CoroutineScope
        get() = CoroutineScope(Dispatchers.IO)

    //In IOS this should be manually called to destroy the scope
    fun clear() {
        mScope.cancel()
    }
}