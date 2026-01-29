import cv2
import numpy as np
img = cv2.imread('C:/Users/migue/Downloads/rojo.jpg')
hsv_img = cv2.cvtColor(img, cv2.COLOR_BGR2HSV)
cv2.imshow("HSV Image", hsv_img)
lower_red = np.array([0, 120, 70])
upper_red = np.array([10, 255, 255])
masking = cv2.inRange(hsv_img, lower_red, upper_red)
cv2.imshow("Identificación_rojo", masking)
cv2.waitKey(0)

