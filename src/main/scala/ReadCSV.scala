import scala.io.Source

object ReadCSV {
  def main(args: Array[String]): Unit = {
    val filename = "src/main/scala/data.csv"
    val bufferedSource = Source.fromFile(filename)
    for (line <- bufferedSource.getLines.drop(1)) {
      val cols = line.split(",").map(_.trim)
      println(s"id: ${cols(0)}, name: ${cols(1)}, age: ${cols(2)}, city: ${cols(3)}")
    }
    bufferedSource.close()
  }
}
