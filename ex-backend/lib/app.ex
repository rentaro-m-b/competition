defmodule Competition.Application do
  use Application
  def start(_type, _args) do
    children = [
      {Bandit, plug: Competition.Plug}
    ]
    Supervisor.start_link(children, strategy: :one_for_one)
  end
end
