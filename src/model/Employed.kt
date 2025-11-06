package model

class Employed {
    var code: Int
    var name: String
    var placeWork: String
    var salary: String
    var oldInCompany: String
    var codeCompany: Int

    constructor(code: Int, name: String,placeWork: String,salary: String,oldInCompany: String,codeCompany: Int){
        this.code = code
        this.name = name
        this.placeWork = placeWork
        this.salary = salary
        this.oldInCompany = oldInCompany
        this.codeCompany = codeCompany
    }
}