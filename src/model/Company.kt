package model


class Company {
    var code: Int
    var name: String
    var address: String
    var city: String
    var phone: String
    var email: String

    constructor(code: Int, name: String, address: String, city: String, phone: String, email: String) {
        this.code = code
        this.name = name
        this.address = address
        this.city = city
        this.phone = phone
        this.email = email
    }


}