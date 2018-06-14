class TimeMap {
    private data class Version(val time: Int, val value: String)
    private val histories = HashMap<String,MutableList<Version>>()
    fun set(key: String, value: String, time: Int) {
        val h = histories.getOrPut(key) { mutableListOf() }
        require(h.isEmpty() || time > h.last().time)
        h.add(Version(time,value))
    }
    fun get(key: String, time: Int): String {
        val h = histories[key] ?: return ""
        var low = 0
        var high = h.size
        while (low < high) {
            val mid = low + (high-low)/2
            if (h[mid].time <= time) low = mid+1 else high = mid
        }
        return if (low == 0) "" else h[low-1].value
    }
}

fun main() {
    val t = TimeMap()
    t.set("page","draft",2); t.set("page","ready",5)
    println(t.get("page",4))
}
