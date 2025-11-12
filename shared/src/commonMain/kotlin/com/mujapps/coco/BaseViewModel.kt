package com.mujapps.coco

import kotlinx.coroutines.CoroutineScope

expect open class BaseViewModel {
    val mScope : CoroutineScope
}