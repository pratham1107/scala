// Import required libraries
import scala.io.Source

// Case class to represent the dataset rows
case class Investment(
  avenue: String,
  fixedDeposits: Int,
  ppf: Int,
  gold: Int,
  stockMarket: String,
  objective: String,
  factor: String,
  expectedReturn: String
)

object FinancialDatasetApp {

  def main(args: Array[String]): Unit = {

    // ---------------------------
    // 1. Create Sample Dataset
    // ---------------------------
    val filename = "src/main/scala/Finance_data1.csv"
    val bufferedSource = Source.fromFile(filename)
    val dataset = bufferedSource.getLines().drop(1).map { line =>
      val cols = line.split(",").map(_.trim)
      Investment(
        avenue = cols(17),
        fixedDeposits = cols(7).toInt,
        ppf = cols(8).toInt,
        gold = cols(9).toInt,
        stockMarket = cols(10),
        objective = cols(12),
        factor = cols(11),
        expectedReturn = cols(16)
      )
    }.toList


    // ---------------------------
    // 2. Print First 5 Rows
    // ---------------------------
    println("First 5 rows of dataset:")
    dataset.take(5).foreach(println)

    // ---------------------------
    // 3. Declare variables
    // ---------------------------
    val fixedDeposits: Int = dataset.head.fixedDeposits
    val ppf: Int = dataset.head.ppf
    val gold: Int = dataset.head.gold
    var stockMarket: String = dataset.head.stockMarket // var since it can change
    println(s"\nSample Variables: FD=$fixedDeposits, PPF=$ppf, Gold=$gold, Stock=$stockMarket")

    // ---------------------------
    // 4. Function: totalWealth
    // ---------------------------
    def totalWealth(fd: Int, ppf: Int, gold: Int): Int = fd + ppf + gold
    println("\nTotal wealth (first row): " + totalWealth(fixedDeposits, ppf, gold))

    // ---------------------------
    // 5. if-else Objective Check
    // ---------------------------
    val obj = dataset.head.objective
    if (obj == "Wealth Creation") println("Objective: Wealth Creation")
    else println("Objective: Savings for Future")

    // ---------------------------
    // 6. For loop over Stock Market
    // ---------------------------
    println("\nStock Market participation:")
    for (row <- dataset) {
      if (row.stockMarket == "Yes") println("Yes")
      else println("No")
    }

    // ---------------------------
    // 7. Pattern Matching for Risk Factor
    // ---------------------------
    println("\nInvestment Risk Levels:")
    for (row <- dataset) {
      row.factor match {
        case "Risk"    => println(s"${row.avenue} -> High Risk")
        case "Returns" => println(s"${row.avenue} -> Balanced")
        case "Growth"  => println(s"${row.avenue} -> Growth Focused")
        case _         => println(s"${row.avenue} -> Unknown Category")
      }
    }

    // ---------------------------
    // 8. List + filter on Gold
    // ---------------------------
    val goldList = dataset.map(_.gold)
    val filteredGold = goldList.filter(_ > 5)
    println(s"\nGold values > 5: $filteredGold")

    // ---------------------------
    // 9. Set of Investment Avenues
    // ---------------------------
    val avenues = dataset.map(_.avenue).toSet
    println(s"\nUnique avenues: $avenues")
    println("Contains Equity? " + avenues.contains("Equity"))

    // ---------------------------
    // 10. Map of Expected Returns
    // ---------------------------
    val returnsMap = Map("Fixed Deposits" -> "10%-20%", "Gold" -> "20%-30%", "PPF" -> "10%-20%")
    println("\nExpected Return for Gold: " + returnsMap("Gold"))

    // ---------------------------
    // 11. reduce to concat percentages
    // ---------------------------
    val percentages = dataset.map(_.expectedReturn)
    val concatenated = percentages.reduce(_ + ", " + _)
    println("\nConcatenated percentages: " + concatenated)

    // ---------------------------
    // 12. groupBy Objective
    // ---------------------------
    val grouped = dataset.groupBy(_.objective).mapValues(_.size)
    println("\nGrouped by Objective: " + grouped)

    // ---------------------------
    // 13. Function investmentStatus
    // ---------------------------
    def investmentStatus(fd: Int, ppf: Int): String = {
      if (fd + ppf > 10) "Above Threshold" else "Below Threshold"
    }
    println("\nInvestment Status (row 1): " + investmentStatus(dataset.head.fixedDeposits, dataset.head.ppf))

    // ---------------------------
    // 14. Average of PPF column
    // ---------------------------
    val ppfValues = dataset.map(_.ppf)
    if (ppfValues.nonEmpty) {
      val avg = ppfValues.sum.toDouble / ppfValues.size
      println(s"\nAverage PPF value: $avg")
    } else {
      println("\nDataset empty - cannot compute average")
    }

    // ---------------------------
    // 15. Tuples: key-value pairs
    // ---------------------------
    val tupleList = List(
      ("Mutual Fund", "20%-30%"),
      ("Fixed Deposits", "10%-20%"),
      ("Gold", "20%-30%")
    )
    println("\nTuple key-value pairs:")
    tupleList.foreach { case (key, value) => println(s"$key -> $value") }

    // ---------------------------
    // 16. Pattern Matching for Return Classification
    // ---------------------------
    println("\nReturn Classification:")
    for (row <- dataset) {
      row.expectedReturn match {
        case "10%-20%" => println(s"${row.avenue} -> Low Return")
        case "20%-30%" => println(s"${row.avenue} -> Medium Return")
        case "30%-40%" => println(s"${row.avenue} -> High Return")
        case _         => println(s"${row.avenue} -> Unknown")
      }
    }

    bufferedSource.close()
  }
}
