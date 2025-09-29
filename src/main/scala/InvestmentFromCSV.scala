import scala.io.Source

case class Investment1(
  avenue: String,
  fixedDeposits: Int,
  ppf: Int,
  gold: Int,
  stockMarket: String,
  objective: String,
  factor: String,
  expectedReturn: String
)

object InvestmentFromCSV {
  def main(args: Array[String]): Unit = {
    val filename = "src/main/scala/data.csv"
    val bufferedSource = Source.fromFile(filename)
    val investments = bufferedSource.getLines().drop(1).map { line =>
      val cols = line.split(",").map(_.trim)
      Investment1(
        avenue = cols(0),
        fixedDeposits = cols(1).toInt,
        ppf = cols(2).toInt,
        gold = cols(3).toInt,
        stockMarket = cols(4),
        objective = cols(5),
        factor = cols(6),
        expectedReturn = cols(7)
      )
    }.toList
    bufferedSource.close()

    println("Imported Investments from CSV:")
    investments.foreach(println)
  }
}
