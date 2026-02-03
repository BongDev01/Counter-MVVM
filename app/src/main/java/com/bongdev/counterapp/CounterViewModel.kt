package com.bongdev.counterapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel(){
    var count = 0

    private val _countNumber = MutableLiveData<Int>()
     val countNumber: LiveData<Int> = _countNumber

    init {
        _countNumber.value = 0
    }

    fun increment(){
        _countNumber.value = (_countNumber.value?:0) + 1
    }




}