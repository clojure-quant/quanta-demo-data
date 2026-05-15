(ns quanta.notebook.demo-data.util
  (:require
   [clojure.string :as str]
   [tablecloth.api :as tc]
   [tick.core :as t]
   [clojure.java.io :as java-io]
   [tech.v3.io :as io]
   [tech.v3.dataset.print :as p])
  (:import (java.io FileNotFoundException)))


(defn load-ds [asset]
  (let [filename (str "demodata/" asset ".nippy.gz")
        filename (java-io/resource filename)
        s (io/gzip-input-stream filename)
        ds (io/get-nippy s)]
    ds))

(defn print-ds [ds]
  (-> ds
      (p/print-range :all)))

