object Tests {
    @JvmStatic
    fun main(args: Array<String>) {
        val t = TimeMap()
        t.set("x","a",2); t.set("x","b",5)
        check(t.get("x",1) == "" && t.get("x",4) == "a" && t.get("x",5) == "b")
        println("Tests passed")
    }
}
