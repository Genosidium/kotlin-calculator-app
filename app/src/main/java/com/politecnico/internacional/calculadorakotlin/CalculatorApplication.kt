package com.politecnico.internacional.calculadorakotlin

import android.app.Application
import com.politecnico.internacional.calculadorakotlin.service.CalculatorService

class CalculatorApplication : Application() {
    val calculatorService = CalculatorService()
}
