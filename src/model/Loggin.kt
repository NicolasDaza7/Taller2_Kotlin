package model

class Loggin {
    var code: Int
    val name: String
    var password: String
    val securityWord: String

    constructor(code: Int,name: String,password: String,securityWord: String){
        this.code = code
        this.name = name
        this.password = password
        this.securityWord = securityWord
    }
}