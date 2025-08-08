from flask import request
import tensorflow as tf
import numpy as np
import cv2

     
def readImg(file):
    file = request.files[file]
    img = file.read()
    img = np.frombuffer(img, dtype=np.uint8)
    img = cv2.imdecode(img, cv2.IMREAD_COLOR)
    return img


def readModel(model_file:str):
    base_path = './models/models-1/'
    model = tf.keras.models.load_model(base_path + model_file)
    return model




  






def imgPreproc(model, img, isScaled:bool=True, isGray:bool=True):
    img_width = model.input_shape[1]
    img_hight = model.input_shape[2]
    img = cv2.resize(img, (img_width, img_hight))
    if(isScaled==False): 
        img = img / 255.0

    if(isGray==False):
        img = cv2.cvtColor(img, cv2.COLOR_BGR2GRAY)
    return img


def modelPred(model, img, class_names:list, activateFunc:str, isOutputActivited:bool=True):
    pred = model.predict(np.array([img]))
    if(isOutputActivited==False): pred = tf.nn.softmax(pred[:])

    pred = np.array(pred).flatten()*100
    predDict = {}


    if(activateFunc=='softmax' or activateFunc=='melanomaSigmoid'):
        for i in range(len(class_names)):
            clas = class_names[i]
            val = round(pred[i],4)
            predDict[clas] = val
        return predDict
    
    elif(activateFunc=='sigmoid'):
        predDict[class_names[0]] = round(pred[0]*1,3)
        predDict[class_names[1]] = round(100 - pred[0],3)
        return predDict