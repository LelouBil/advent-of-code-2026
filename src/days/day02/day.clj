(ns days.day02.day
  (:require
   [clojure.string :as str]
   [main]))


(def path (lazy-seq (concat (str/split "roygbv" #"") path)))

(defn walk [path count] (
                         
                         ))

(def day {
          :path *file*
          :parse (fn [text] (drop-last 1 (str/split text #"")))
          :step1 (fn [input] (take-while (partial not= "g") path))
          :step2 (fn [input] (take 1 path))
          })

(main/run-day day)
