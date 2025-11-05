package org.example.project.dependencies

import androidx.lifecycle.ViewModel

class MyViewModel(
    private val repository: MyRepository
) : ViewModel() {
    fun getHelloWorldString():String {
        return repository.helloWorld()
    }
}