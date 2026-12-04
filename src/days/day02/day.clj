(ns days.day02.day
  (:require
    [clojure.string :as str]
    [main]))


(def path-block (str/split "roygbv" #""))

(def path (lazy-seq (concat path-block path)))

(defn walk
  ([instructions] (walk path instructions 0))
  ([
    remaining-path
    remaining-instructions
    cur-distance
    ] (if (empty? remaining-instructions) cur-distance (let [
                                                             cur-instruction (first remaining-instructions)
                                                             next-instructions (rest remaining-instructions)
                                                             remaining-path (drop 1 remaining-path) ; always advance at least 1
                                                             took (take-while (partial not= cur-instruction) remaining-path) ; remaining except first, can be zero
                                                             took-count (+ 1 (count took)) ; always advance at least 1
                                                             next-path (drop (- took-count 1) remaining-path)
                                                             ]
                                                         (walk next-path next-instructions (+ took-count cur-distance))
                                                         ;[
                                                         ; next-instructions
                                                         ; took-count
                                                         ; (take 15 next-path)
                                                         ; ]
                                                         ))
   )
  )

(def pos-map (
              let
               [
                splat (str/split ["oygbvr"] #"")
                ]
               (zipmap splat range)
              ))

(defn comp [a b] (> (pos-map a) (pos-map b)))

(def day {
          :path  *file*
          :parse (fn [text] (drop-last 1 (str/split text #"")))
          :step1 (fn [input] (walk input))
          :step2 (fn [input] (sort input comp))
          })

(main/run-day day)
