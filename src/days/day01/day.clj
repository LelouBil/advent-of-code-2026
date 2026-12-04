(ns days.day01.day
  (:require
   [clojure.string :as str]
   [main]))

(defn count-freqs [xs] (reduce #(assoc %1 %2 (+ (get %1 %2 0) 1)) {} xs))

(defn common [input invert] (->>
                              input
                              (count-freqs)
                              (sort-by second)
                              (map first)
                              (#(if invert (take-last 3 %1) (take 3 %1)))
                              (reduce * 1)))
(def day {
          :path *file*
          :parse (fn [text] (map parse-long (str/split-lines text)))
          :step1 (fn [input] (common input true))
          :step2 (fn [input] (common input false))
          })

(main/run-day day)
