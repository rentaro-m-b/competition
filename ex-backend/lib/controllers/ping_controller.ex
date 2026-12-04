defmodule Competition.Controllers.Ping do
  alias Competition.Controllers.Response

  @derive JSON.Encoder
  defstruct [:ping]

  def handle() do
    %Response{
      status_code: 200,
      content_type: "application/json",
      body: JSON.encode!(%__MODULE__{ping: "pong"})
    }
  end
end
