package org.ntic.flights.data

import com.sun.media.sound.InvalidFormatException
import java.time.{DateTimeException, LocalDate}

/**
 * This class is used to represent a date of a flight
 *
 * @param day: Int
 * @param month: Int
 * @param year: Int
 */
case class FlightDate(day: Int,
                      month: Int,
                      year: Int) {
  lazy override val toString: String = f"$day%02d/$month%02d/$year%04d"
}

object FlightDate {
  /**
   * This function is used to convert a string to a FlightDate
   * @param date: String
   * @return FlightDate
   */
  def fromString(date: String): FlightDate = {
    val descomposed_date:List[Int] = date.split(" ")(0).split("/").map(_.toInt).toList

    descomposed_date match {
      case List(month: Int,day: Int, year: Int) =>
        require(year >= 1987 && month >= 1 && month <= 12 && day >= 1 && day <= 31)
        try {
          LocalDate.of(year, month, day)
          FlightDate(day, month, year)
        } catch {
          case _: DateTimeException =>
            throw new AssertionError(s"Fecha inválida: $day/$month/$year")
        }
      case _ =>
        throw new InvalidFormatException(s"$date tiene un formato inválido")
    }
  }


}
