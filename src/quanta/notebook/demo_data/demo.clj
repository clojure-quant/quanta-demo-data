(ns quanta.notebook.demo-data.demo
  (:require
   [quanta.notebook.demo-data.util :refer [load-ds print-ds]]))

(load-ds "EURCHF")
(load-ds "GBPJPY")
(load-ds "USDJPY")

(-> (load-ds "EURCHF")
    (print-ds))