import cv2

img = cv2.imread('C:/Users/migue/Downloads/goku.jpg', cv2.IMREAD_GRAYSCALE)
imga = cv2.equalizeHist(img)

cv2.imshow("Original", img)
cv2.imshow("Ecualizada", imga)
cv2.waitKey(0)