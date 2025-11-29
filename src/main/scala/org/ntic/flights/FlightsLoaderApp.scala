package org.ntic.flights

import org.ntic.flights.data.{Flight, FlightsFileReport, Row, Airport}

import scala.util.Try

object FlightsLoaderApp extends App {

  val fileLines: Seq[String] = FileUtils.getLinesFromFile(FlightsLoaderConfig.filePath)
  val rows: Seq[Try[Row]] = FileUtils.loadFromFileLines(fileLines)
  val flightReport: FlightsFileReport = FlightsFileReport.fromRows(rows)
  val flights: Seq[Flight] = flightReport.flights



  for (c <- FlightsLoaderConfig.filteredOrigin){

    val filteredFlights: Seq[Flight] = flights.filter(_.origin.code == c)
    val delayedFlights: Seq[Flight] = filteredFlights.filter(x => x.isDelayed).sorted
    val notDelayedFlights: Seq[Flight] = filteredFlights.filter(x => !x.isDelayed).sorted

    val delayedFlightsObj: String = s"${FlightsLoaderConfig.outputDir}${c}_delayed.obj"
    val flightsObj: String = s"${FlightsLoaderConfig.outputDir}${c}.obj"

    FileUtils.writeFile(delayedFlights,delayedFlightsObj)
    FileUtils.writeFile(notDelayedFlights,flightsObj)


  }


  println(flightReport)


}
