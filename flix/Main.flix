trait Callable[t] {
    pub def call(x: t): Unit \ IO
}

instance Callable[String] {
    pub def call(x: String): Unit \ IO =
        x |> println
}

instance Callable[List[t]] with Callable[t] {
    pub def call(x: List[t]): Unit \ IO =
        List.forEach(Callable.call, x)
}

def main(): Unit \ IO =
    Callable.call("Hello, Trait");
    Callable.call("Hello," :: "Trait" :: "for" :: "List[String]" :: Nil)
