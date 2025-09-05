package example

object Main {

  def main(args: Array[String]): Unit = {
    println(foo(Array(1, 2, 3), 5L))
  }

  def foo: (Array[Int], Long) => Long = { (array, z) =>
    array.foldRight(z)(_ - _)
  }

}
