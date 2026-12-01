(ns days.day01.day
  (:require
   [clojure.string :as str]
   [main])
  (:import
   (main Day)))


(defn count-freqs [xs] (reduce #(assoc %1 %2 (+ (get %1 %2 0) 1)) {} xs))


(defn common [input invert] (->>
                              input
                              (count-freqs)
                              (sort-by #(get %1 1))
                              (map #(get %1 0))
                              (#(if invert (reverse %1) (identity %1)))
                              (take 3)
                              (reduce * 1)))
(def day (Day.
           *file*
           (fn [text] (map parse-long (str/split-lines text)))
           (fn [input] (common input true))
           (fn [input] (common input false))))

(main/run_day day)

