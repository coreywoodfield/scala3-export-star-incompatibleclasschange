
class Test(private val str: String) extends AnyVal {
  export str.*
}

@main
def main(): Unit = new Test("foo")
