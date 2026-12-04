defmodule ExBackendTest do
  alias Competition.App
  use ExUnit.Case

  test "greets the world" do
    assert App.hello() == :world
  end
end
